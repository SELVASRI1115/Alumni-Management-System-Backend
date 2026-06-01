package com.kit.ams.repository;

import com.kit.ams.model.MentorshipEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MentorshipEventRepository extends JpaRepository<MentorshipEvent, Long> {
}
