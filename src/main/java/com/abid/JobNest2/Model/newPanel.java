package com.abid.JobNest2.Model;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("newPanel")
public class newPanel {

    @GetMapping("newPanel/newPanels")
    public String newPanels(){

        return "newPanel";
    }
}













