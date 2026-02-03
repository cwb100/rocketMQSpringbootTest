package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Component;

@Component
public class ExtNormalProducer {

    /**
     * 变量名也会引起spring的bean注入，所以这里不能用rocketMQTemplate
     * 除非直接指定
     * org.springframework.beans.factory.BeanNotOfRequiredTypeException:
     * Bean named 'rocketMQTemplate' is expected to be of type 'org.bilu.springbootmqrocket.config.ExtRocketMQTemplate'
     * but was actually of type 'org.apache.rocketmq.spring.core.RocketMQTemplate
     */
    @Resource(name = "extRocketMQTemplate")
    private ExtRocketMQTemplate rocketMQTemplate;

    //发送普通消息
    public void send(String topic, String message) {
        rocketMQTemplate.convertAndSend(topic, message);
    }

    //发送同步消息
    //syncSend方法接受object参数，作为msg的payload，通过msgBuilder创建msg
    //注意，该msgBuilder是spring的msgBuilder，后续会通过converter再将msg转换为rocketMQ的msg
    public SendResult sendSync(String topic, String msg){
        System.out.println("send: " + topic + msg);
        return rocketMQTemplate.syncSend(topic, msg);
    }

    //发送异步消息
    //异步消息保证消息不丢失，但无法保证消息的顺序，相较于同步消息，异步消息的并发性更高
    public void sendAsync(String topic, String msg){
        rocketMQTemplate.asyncSend(topic, msg, new SendCallback() {
            @Override
            public void onSuccess(SendResult sendResult) {
                System.out.println(sendResult);
            }

            @Override
            public void onException(Throwable throwable) {
                throwable.printStackTrace();
            }

        });
    }

}
