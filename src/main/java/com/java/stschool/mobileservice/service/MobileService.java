package com.java.stschool.mobileservice.service;

import com.java.stschool.mobileservice.MobileServiceApplication;
import com.java.stschool.mobileservice.entity.Mobile;
import com.java.stschool.mobileservice.exceptions.ProductExistsException;

public interface MobileService {
   public Mobile createItem(Mobile mobile) throws ProductExistsException;
}
