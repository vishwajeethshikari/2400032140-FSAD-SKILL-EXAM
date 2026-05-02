package com.klef.fsad.exam.repoistory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.model.Model;

public interface Paymentrepository extends JpaRepository<Model, Long> {

}