package com.example.sweater.service;

import com.example.sweater.domain.Message;
import com.example.sweater.domain.User;
import com.example.sweater.repos.MessageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class MessageService {

    @Autowired
    private MessageRepo messageRepo;

    @Value("${upload.path}")
    private String uploadPath;

    public Page<Message> getMessages(String filter, int page) {
        PageRequest pageRequest = PageRequest.of(page, 10, Sort.by("id").descending());
        
        if (StringUtils.hasText(filter)) {
            List<Message> filteredMessages = messageRepo.findByTag(filter);
            int start = (int) pageRequest.getOffset();
            int end = Math.min((start + pageRequest.getPageSize()), filteredMessages.size());
            
            if (start >= filteredMessages.size()) {
                return new PageImpl<>(filteredMessages, pageRequest, filteredMessages.size());
            }
            
            return new PageImpl<>(
                filteredMessages.subList(start, end),
                pageRequest,
                filteredMessages.size()
            );
        } else {
            return messageRepo.findAll(pageRequest);
        }
    }

    public Message addMessage(String text, String tag, User author, 
                              org.springframework.web.multipart.MultipartFile file) 
            throws IOException {
        
        // Валидация входных данных
        if (!StringUtils.hasText(text)) {
            throw new IllegalArgumentException("Текст сообщения не может быть пустым");
        }

        Message message = new Message(text, tag, author);

        if (file != null && !file.getOriginalFilename().isEmpty()) {
            File uploadDir = new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            String uuidFile = UUID.randomUUID().toString();
            String resultFilename = uuidFile + "." + file.getOriginalFilename();

            file.transferTo(new File(uploadPath + "/" + resultFilename));

            message.setFilename(resultFilename);
        }

        return messageRepo.save(message);
    }

    public List<Message> findByTag(String tag) {
        return messageRepo.findByTag(tag);
    }

    public Iterable<Message> findAll() {
        return messageRepo.findAll();
    }
}
