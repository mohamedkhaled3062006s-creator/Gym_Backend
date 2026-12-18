package com.example.testGym.Service;

import com.example.testGym.Repository.MemberRepository;
import com.example.testGym.model.Member;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@AllArgsConstructor
public class MemberServiceImpl implements MemberService{
    public final MemberRepository memberRepository;
    @Override
    public Member createMember(Member member){
        return memberRepository.save(member);
    }
    @Override
    public List<Member> getAllMembers(){
        return memberRepository.findAll();
    }
    @Override
    public void deleteMemberById(Long id){
         memberRepository.deleteById(id);
    }

    @Override
    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElse(null);
    }

    @Override
    public Member updateMember(Long id, Member member) {
        Member old=getMemberById(id);
        old.setFullName(member.getFullName());
        old.setEmail(member.getEmail());
        old.setPhone(member.getPhone());
        return memberRepository.save(old);

    }


}
