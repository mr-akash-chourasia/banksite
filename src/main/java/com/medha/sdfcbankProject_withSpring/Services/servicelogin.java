package com.medha.sdfcbankProject_withSpring.Services;

import com.medha.sdfcbankProject_withSpring.Model.Ragiser;
import com.medha.sdfcbankProject_withSpring.Repositry.ragisterrepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class servicelogin implements serviceforlogin {

    @Autowired
    private ragisterrepositry ragi;


    @Override
    public Boolean savedatauser(Ragiser ragister) {

        if (ragister!=null){
            ragi.save(ragister);
            return true;
        }
        return false;
    }
}
