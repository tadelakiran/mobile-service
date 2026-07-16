package com.java.stschool.mobileservice.respository;


import com.java.stschool.mobileservice.entity.Mobile;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MobileRepository  extends JpaRepository<Mobile , Integer{
//    static Optional<Mobile> findById(int id) {
//        return null;
//    }
}
