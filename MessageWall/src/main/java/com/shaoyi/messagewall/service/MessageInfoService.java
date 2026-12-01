package com.shaoyi.messagewall.service;

import com.shaoyi.messagewall.mapper.MessageInfoMapper;
import com.shaoyi.messagewall.model.MessageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageInfoService {
    @Autowired
    private MessageInfoMapper messageInfoMapper;

    public List<MessageInfo> queryAll(){
        return messageInfoMapper.queryAll();
    }

    public Integer addMessage(MessageInfo messageInfo){
        return messageInfoMapper.addMessage(messageInfo);
    }
}
