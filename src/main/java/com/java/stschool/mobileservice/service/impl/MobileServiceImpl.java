package com.java.stschool.mobileservice.service.impl;

import com.java.stschool.mobileservice.entity.Mobile;
import com.java.stschool.mobileservice.exceptions.ProductExistsException;
import com.java.stschool.mobileservice.respository.MobileRepository;
import com.java.stschool.mobileservice.service.MobileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class MobileServiceImpl implements MobileService {
    @Override
    public Mobile createItem(Mobile mobile) throws ProductExistsException {
        MobileRepository.findById(int).
    }
}

