package com.bahiamaislimpa.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.ByteArrayResource;

import jakarta.mail.internet.MimeMessage;

public class EmailService {
	 @Autowired
	    private JavaMailSender mailSender;

	    public void enviarDenuncia(String local, String descricao, MultipartFile foto, MultipartFile audio) {
	        try {
	            MimeMessage message = mailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(message, true);

	            helper.setTo("secretaria@meioambiente.ba.gov.br");
	            helper.setSubject("Nova denúncia de descarte irregular");
	            
	            String corpo = "Local: " + local + "\n\nDescrição: " + descricao;
	            helper.setText(corpo);

	            if (foto != null && !foto.isEmpty()) {
	                helper.addAttachment(foto.getOriginalFilename(), new ByteArrayResource(foto.getBytes()));
	            }

	            if (audio != null && !audio.isEmpty()) {
	                helper.addAttachment(audio.getOriginalFilename(), new ByteArrayResource(audio.getBytes()));
	            }

	            mailSender.send(message);
	        } catch (Exception e) {
	            throw new RuntimeException("Erro ao enviar o e-mail", e);
	        }
	    }
}
