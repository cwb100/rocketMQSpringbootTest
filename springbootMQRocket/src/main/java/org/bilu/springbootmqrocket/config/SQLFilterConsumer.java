package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.client.consumer.MessageSelector;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;


//这里用了lifecycleListener, 也拦截在consumer启动之前，对其做一些设置和信息获取
@Component
@RocketMQMessageListener(consumerGroup = "SQLFilterConsumerGroup", topic = "${rocketmq.consumer.topic}",
    instanceName = "SQLFilterConsumer")
public class SQLFilterConsumer implements RocketMQListener<MessageExt>, RocketMQPushConsumerLifecycleListener {

    private String consumerName;

    @Value("${rocketmq.consumer.topic}")
    private String topic;

    @Override
    public void onMessage(MessageExt msgExt) {
        System.out.println(consumerName + " receive message: " + new String(msgExt.getBody(), StandardCharsets.UTF_8) + " TAG: " + msgExt.getTags() +
                " properties: " + msgExt.getProperties().get("a"));
    }

    //不过这样写会有一个问题，就是当使用getProducer时，会发现他的selectorType还是TAG，即listener的注册早于prepareStart，所以该方法称为最后一步
    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        this.consumerName = consumer.getConsumerGroup() + "-" + consumer.getInstanceName();
        try {
            consumer.subscribe(topic, MessageSelector.bySql("TAGS is not null and TAGS = 'tag1' and a is not null and a = 3"));
        } catch (MQClientException e) {
            e.printStackTrace();
        }
    }
}
