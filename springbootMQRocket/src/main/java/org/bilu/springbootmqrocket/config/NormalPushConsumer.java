package org.bilu.springbootmqrocket.config;


import jakarta.annotation.Resource;
import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.stereotype.Component;


/*
 * @Description: 简单的push consumer
 * @Author: bilu
 * @note: 在默认情况下，该consumer是集群模式，concurrent
 */
@Component
@RocketMQMessageListener(consumerGroup = "NormalPushConsumerGroup", topic = "${rocketmq.consumer.topic}", instanceName = "NormalPushConsumer")
public class NormalPushConsumer implements RocketMQListener<MessageExt>, RocketMQPushConsumerLifecycleListener {

    private String consumerName;

    @Override
    public void onMessage(MessageExt msgExt) {
        System.out.println(consumerName + " receive message: " + new String(msgExt.getBody()) + " TAG: " + msgExt.getTags());
    }

    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        this.consumerName = consumer.getConsumerGroup() + "-" + consumer.getInstanceName();
    }
}
