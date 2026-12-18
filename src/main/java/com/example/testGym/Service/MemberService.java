package com.example.testGym.Service;

import com.example.testGym.model.Member;

import java.util.*;

public interface MemberService {
     Member createMember(Member member);
     List<Member> getAllMembers();
     void deleteMemberById(Long id);
     Member getMemberById(Long id);
    Member updateMember(Long id ,Member member);
}
