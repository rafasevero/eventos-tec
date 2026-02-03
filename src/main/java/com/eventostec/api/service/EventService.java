package com.eventostec.api.service;

import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetUrlRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Objects;
import java.util.UUID;

@Service
public class EventService {

    @Value("${aws.s3.bucket-name}")
    private String bucketName;

    @Autowired
    private S3Client s3Client;

    @Autowired
    private EventRepository repository;

    public Event createEvent(EventRequestDTO data){
        String imgUrl = "";

        if(data.image() != null){
            imgUrl = this.uploadImg(data.image());
        }

        Event newEvent = new Event();
        newEvent.setTitle(data.title());
        newEvent.setDescription(data.description());
        newEvent.setEventUrl(data.eventUrl());
        newEvent.setDate(new Date(data.date())); //transformando a data em timestamp
        newEvent.setImgUrl(imgUrl);
        newEvent.setRemote(data.remote());

        repository.save(newEvent); //recupera o id

        return newEvent;
    }

    private String uploadImg(MultipartFile multipartFile){ // faz a ponte entre o arquivo que o usuário enviou e a nuvem da AWS,prepara o arquivo e o "arremessa" para dentro do Bucket.
        String filename = UUID.randomUUID() + "-" + multipartFile.getOriginalFilename(); //cria um nome único e exclusivo para a imagem antes de enviá-la para o bucket no S3

        try{ //converte um arquivo recebido via web, envia para a (S3), apaga o arquivo temporário do servidor e retorna (URL) arquivo
            File file = this.convertMultiparToFile(multipartFile); //converte o file recebido p arquivo temporario
            s3Client.putObject(PutObjectRequest.builder() //envia p S3
                    .bucket(bucketName)
                    .key(filename)
                    .build(),
                    file.toPath());
            file.delete(); //deleta p n encher o serv

            // gera a URL
            GetUrlRequest getUrlRequest = GetUrlRequest.builder()
                    .bucket(bucketName)
                    .key(filename)
                    .build();

            return s3Client.utilities().getUrl(getUrlRequest).toString();
        }
        catch (Exception e){
            System.out.println("Erro ao subir arquivo");
            e.printStackTrace();
            return "ERRO_NO_S3";
        }

    }

    private File convertMultiparToFile(MultipartFile multipartFile) throws IOException { //pega o que foi recebido na request,cria um arquivo local na maquina p fazer o upload na s3
        File convFile = new File(Objects.requireNonNull(multipartFile.getOriginalFilename()));
        FileOutputStream fos = new FileOutputStream((convFile));
        fos.write(multipartFile.getBytes());
        fos.close();
        return convFile;
    }
}
