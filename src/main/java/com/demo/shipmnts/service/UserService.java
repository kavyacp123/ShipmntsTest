package com.demo.shipmnts.service;

import com.demo.shipmnts.dto.*;
import com.demo.shipmnts.entity.User;
import com.demo.shipmnts.entity.UserRecord;
import com.demo.shipmnts.exception.EmailAlreadyExists;
import com.demo.shipmnts.exception.ResourceNotFoundException;
import com.demo.shipmnts.repository.UserRecordRepository;
import com.demo.shipmnts.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class UserService {
    UserRepository userRepository;
    UserRecordRepository userRecordRepository;
    @Autowired
    public UserService(UserRepository userRepository, UserRecordRepository userRecordRepository) {
        this.userRepository = userRepository;
        this.userRecordRepository = userRecordRepository;
    }

    public CreateResdto create (Createdto createdto){
        CreateResdto reg=new CreateResdto();
        if(!userRepository.existsByemail(createdto.getEmail())){
            User u= new User(createdto.getName(),createdto.getEmail());
            userRepository.save(u);
             User red=userRepository.findbyEmail(createdto.getEmail());

             reg.setId(red.getId());
             reg.setName(red.getName());
             reg.setEmail(red.getEmail());
        }else{
            throw new EmailAlreadyExists(createdto.getEmail());
        }
        return reg;
    }


@Transactional
    public connSuccDTO connectionreq(connReqDto connReqDto){
        if(connReqDto.getTo_Id()== connReqDto.getFrom_Id()){
            throw new RuntimeException("Cannot connect to itself ");
        }
        else{
            if(userRecordRepository.existsByUserId(connReqDto.getTo_Id())
                    ||userRepository.existsByUser_toId(connReqDto.getTo_Id())
                        || userRecordRepository.existsByUserId(connReqDto.getFrom_Id())
                    ||userRepository.existsByUser_toId(connReqDto.getFrom_Id())
                    ){
                        throw  new RuntimeException("any one of id has already record ") ;
            }

            if(userRepository.existsById(connReqDto.getFrom_Id())&&userRepository.existsById(connReqDto.getTo_Id())){
            User U=userRepository.findById(connReqDto.getFrom_Id())
                    .orElseThrow();
            User U1=userRepository.findById(connReqDto.getTo_Id())
                    .orElseThrow();

            UserRecord userRecord= new UserRecord();
            userRecord.setUser(U);
            U.setCreatedAt(LocalDateTime.now());
            U1.setCreatedAt(LocalDateTime.now());
            U.setUser_to(U1);
            userRepository.save(U);

            userRecordRepository.save(userRecord);

            connSuccDTO connSuccDTO=new connSuccDTO(userRecord.getId(),U.getId(),U1.getId());

            return connSuccDTO;
            }
            else throw new ResourceNotFoundException("user not found");
        }
    }


   public respConnectionDto connectionAction(ConActionReq conActionReq, Long Id){
//        //User user=UserRepository.findById(Id).orElseThrow();
//        if(conActionReq.getAction()=="accepted"){
//          //  User fromuser=UserRepository.findByUser_toId(Id);
//            UserRecord UR=UserRecord.findbyuserId(fromuser.getId());
//            user.setAcceptedAt(LocalDateTime.now());
//            fromuser.setAcceptedAt(LocalDateTime.now());
//
//            respConnectionDto res=new respConnectionDto();
//            res.setFromUserId(fromuser.getId());
//            res.setToUserId(user.getId());
//            res.setCreatedAt(user.getCreatedAt());
//            res.setAcceptedAt(user.getAcceptedAt());
//            res.setStatus("ACCEPTED");
//        }else {
//
//        }
        return null;
    }


}
