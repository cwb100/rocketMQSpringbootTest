package org.bilu.springbootmqrocket.config;


import jakarta.annotation.Resource;
import org.apache.rocketmq.client.exception.MQClientException;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderlyProducer {

    @Resource
    private RocketMQTemplate rocketMQTemplate;
    private int mqsSize;


    //这里通过hashKey来选择对应的MsgQueue；最终的实现代码如下
    /*
        SendResult sendResult = this.producer.send(rocketMsg, this.messageQueueSelector, hashKey, timeout);
        如上hashkey最终会传入MessageQueueSelector的select方法中，最终会调用MessageQueueSelectorByHash的select方法，
        public class SelectMessageQueueByHash implements MessageQueueSelector {
            public MessageQueue select(List<MessageQueue> mqs, Message msg, Object arg) {
                int value = arg.hashCode() % mqs.size();
                if (value < 0) {
                    value = Math.abs(value);
                }

                return (MessageQueue)mqs.get(value);
            }
        }
     */
    //通过一步步追踪可以发现arg，即hashKey，最终会传入MessageQueueSelector的select方法中

    public void send(String msg) {
        getQueueSize();
        //换一个topic，因为前面的太多了
        //将property也发送
        for(int i = 0;i < 10;i++){
            Message<String> message = MessageBuilder.withPayload(msg+ i)
                    .setHeader("a", Math.abs(String.valueOf(i).hashCode() % mqsSize))
                    .build();
            rocketMQTemplate.syncSendOrderly("springBootTestOrderly", message, String.valueOf(i));
        }
    }

    private void getQueueSize(){
        try {
            mqsSize = rocketMQTemplate.getProducer().fetchPublishMessageQueues("springBootTestOrderly").size();
        } catch (MQClientException e) {
            e.printStackTrace();
        }

    }

}
