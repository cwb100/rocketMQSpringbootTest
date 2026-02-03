package org.bilu.springbootmqrocket.config;


import org.apache.rocketmq.client.consumer.DefaultMQPushConsumer;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.apache.rocketmq.spring.core.RocketMQPushConsumerLifecycleListener;
import org.springframework.stereotype.Component;

@Component
@RocketMQMessageListener(topic = "springBootTestOrderly",consumerGroup = "OrderlyConsumerGroup", instanceName = "OrderlyConsumer",
    consumeMode = ConsumeMode.ORDERLY)
public class OrderlyConsumer implements RocketMQListener<MessageExt>, RocketMQPushConsumerLifecycleListener {

    private String consumerName;

    @Override
    public void onMessage(MessageExt messageExt) {
        System.out.println(consumerName + " receive message: " + new String(messageExt.getBody()) + " MsgProperty: " +
                messageExt.getProperties().get("a"));
    }

    @Override
    public void prepareStart(DefaultMQPushConsumer consumer) {
        this.consumerName = consumer.getConsumerGroup() + "-" + consumer.getInstanceName();
    }
}
