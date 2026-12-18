package com.example.testGym.controller;

import com.example.testGym.Service.MemberService;
import com.example.testGym.model.Member;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Member")
@CrossOrigin(origins = "*")
@AllArgsConstructor
public class MemberController {
    public final MemberService memberService;
    @PostMapping("/create")
    public Member createMember(@RequestBody Member member){
        return  memberService.createMember(member);
    }
    @GetMapping("/getMembers")
    public List <Member>  getAllMembers(){
        return memberService.getAllMembers();
    }
    @DeleteMapping("/deleteBy/{id}")
    public void deleteById(@PathVariable Long id){
        memberService.deleteMemberById(id);
    }
    @GetMapping("/getMemberBy/{id}")
    public Member getMemberById(@PathVariable Long id ){
        return memberService.getMemberById(id);
    }
    @PutMapping("/updateMember/{id}")
    public Member updateMember(@PathVariable Long id,@RequestBody Member member){
        return memberService.updateMember(id,member);

    }

}
