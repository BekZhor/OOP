package sis2;

import java.util.HashMap;

public class IDandPasswords {

    HashMap<String,String> logininfo = new HashMap<String,String>();

    IDandPasswords(){

        logininfo.put("person","password");
        logininfo.put("person1","password1");

    }

    public HashMap getLoginInfo(){
        return logininfo;
    }
}
