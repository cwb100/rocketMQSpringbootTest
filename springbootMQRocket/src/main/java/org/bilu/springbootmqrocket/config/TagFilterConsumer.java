package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

//不把sql和tag的写在一个组里，不然两个消费者会抢消息
//可以将过滤写在监听器注解中，另法可见SQLFilterConsumer
@Component
@RocketMQMessageListener(consumerGroup = "TagFilterConsumerGroup", topic = "${rocketmq.consumer.topic}", selectorExpression = "tag1 || tag2",
        instanceName = "tagFilterConsumer")
public class TagFilterConsumer implements RocketMQListener<MessageExt>, RocketMQPushConsumerLifecycleListener {

    private String consumerName;

    @Override
    public void onMessage(MessageExt msgExt) {
        System.out.println(consumerName + " receive message: " + new String(msgExt.getBody(), StandardCharsets.UTF_8) + " TAG: " + msgExt.getTags());
    }

    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        this.consumerName = consumer.getConsumerGroup() + "-" + consumer.getInstanceName();
    }
}
