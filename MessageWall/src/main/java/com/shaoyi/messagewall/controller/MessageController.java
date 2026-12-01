package com.shaoyi.messagewall.controller;

import com.shaoyi.messagewall.model.MessageInfo;
import com.shaoyi.messagewall.service.MessageInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/message")
public class MessageController {
    @Autowired
    private MessageInfoService messageInfoService;
    @RequestMapping("/getlist")
    public List<MessageInfo> getList() {
        return messageInfoService.queryAll();
    }


    @RequestMapping("/publish")
    public boolean publish(MessageInfo messageInfo){
        System.out.print(messageInfo);

        if(StringUtils.hasText(messageInfo.getFrom())
                && StringUtils.hasText(messageInfo.getTo())
                && StringUtils.hasText(messageInfo.getMessage())){
            messageInfoService.addMessage(messageInfo);
            return true;
        }
        return false;
    }
}
