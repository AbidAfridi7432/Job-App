package com.abid.JobNest2.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

public class adminController {



    @Controller
    @RequestMapping("/admin")
    public class adminControler {

        @GetMapping("/admin/dashboard")
        public String dashboard() {

            return "admin";
        }
    }
}
