package org.bilu.springbootmqrocket.config;

import jakarta.annotation.Resource;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class BatchProducer {

    @Resource
    private RocketMQTemplate rocketMQTemplate;

    //Template所接受集合虽然使用泛型Collection<T>，但T extends Message
    //这里只做简单的测试，也即将msg内容进行复制，不然写url传参太麻烦了
    public void sendBatch(String topic, String msg){
        List<String> msgs = Arrays.asList(msg+"1", msg+"2", msg+"3");
        List<Message<String>> messages = msgs.stream()
                .map(m -> MessageBuilder.withPayload(m).build())
                .toList();
        rocketMQTemplate.syncSend(topic, messages);
    }
}
