package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(consumerGroup = "BroadcastConsumerGroup", topic = "${rocketmq.consumer.topic}", messageModel = MessageModel.BROADCASTING,
        instanceName = "BroadcastConsumer")
public class BroadcastConsumer implements RocketMQListener<String>, RocketMQPushConsumerLifecycleListener {

    private String consumerName;

    @Override
    public void onMessage(String s) {
        System.out.println(consumerName + " receive message: " + s);
    }

    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        this.consumerName = consumer.getConsumerGroup() + "-" + consumer.getInstanceName();
    }
}
