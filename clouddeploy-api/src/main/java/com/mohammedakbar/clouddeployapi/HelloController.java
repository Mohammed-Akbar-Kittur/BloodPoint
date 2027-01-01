package com.mohammedakbar.clouddeployapi;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import java.util.Map;
@RestController
public class HelloController {
    JdbcTemplate db;

    public HelloController(JdbcTemplate db) {
        this.db = db;
        db.execute("CREATE TABLE IF NOT EXISTS donors (name VARCHAR(100), blood_group VARCHAR(30), mobile VARCHAR(20) PRIMARY KEY, city VARCHAR(100))");
        db.update("UPDATE donors SET mobile = '+91' || mobile WHERE mobile NOT LIKE '+%'");
        db.update("DELETE FROM donors WHERE "
            + "(mobile LIKE '+91%' AND LENGTH(mobile) <> 13) OR "
            + "(mobile LIKE '+92%' AND LENGTH(mobile) <> 13) OR "
            + "(mobile LIKE '+880%' AND LENGTH(mobile) <> 14) OR "
            + "(mobile LIKE '+977%' AND LENGTH(mobile) <> 14) OR "
            + "(mobile LIKE '+94%' AND LENGTH(mobile) <> 12) OR "
            + "(mobile LIKE '+971%' AND LENGTH(mobile) <> 13) OR "
            + "(mobile LIKE '+966%' AND LENGTH(mobile) <> 13) OR "
            + "(mobile LIKE '+974%' AND LENGTH(mobile) <> 12) OR "
            + "(mobile LIKE '+965%' AND LENGTH(mobile) <> 12) OR "
            + "(mobile LIKE '+968%' AND LENGTH(mobile) <> 12) OR "
            + "(mobile LIKE '+65%' AND LENGTH(mobile) <> 11) OR "
            + "(mobile LIKE '+44%' AND LENGTH(mobile) <> 13) OR "
            + "(mobile LIKE '+61%' AND LENGTH(mobile) <> 12) OR "
            + "(mobile LIKE '+1%' AND LENGTH(mobile) <> 12)");
    }

    String style() {
        return "<style>body{font-family:Arial,sans-serif;background:#fff5f5;margin:0;padding-bottom:40px;text-align:center;}"
             + "h1{background:linear-gradient(135deg,#b71c1c,#e53935);color:white;padding:38px 10px;margin:0;font-size:44px;}"
             + "h2{color:#c62828;margin-top:35px;}.tag{font-size:20px;margin-top:25px;}.sub{color:gray;}"
             + ".btn{display:inline-block;background:#c62828;color:white;padding:14px 28px;text-decoration:none;border-radius:30px;font-size:18px;margin:15px 0;}"
             + ".group{width:74px;height:74px;border-radius:50%;border:2px solid #c62828;background:white;color:#c62828;font-size:18px;font-weight:bold;margin:8px;cursor:pointer;}"
             + ".group:hover{background:#c62828;color:white;}input,select{width:260px;padding:11px;margin-top:6px;border:1px solid #ccc;border-radius:8px;font-size:16px;}"
             + ".code{width:150px;}.num{width:170px;}"
             + ".submit{background:#c62828;color:white;border:none;padding:13px 34px;border-radius:30px;font-size:17px;cursor:pointer;margin:6px;}"
             + ".card{background:white;width:300px;margin:14px auto;padding:18px;border-radius:14px;box-shadow:0 3px 12px rgba(0,0,0,.12);}"
             + ".help{background:white;width:340px;max-width:90%;margin:14px auto;padding:18px 24px;border-radius:14px;box-shadow:0 3px 12px rgba(0,0,0,.12);text-align:left;line-height:1.6;}"
             + ".warn{background:#fff8e1;border:2px solid #f9a825;color:#6d4c00;width:340px;max-width:90%;margin:20px auto;padding:14px 20px;border-radius:14px;line-height:1.6;}"
             + ".about{width:340px;max-width:90%;margin:35px auto 0;color:#555;line-height:1.6;}"
             + ".hero{width:100%;height:340px;object-fit:cover;display:block;}"
             + ".gallery{display:flex;justify-content:center;gap:14px;flex-wrap:wrap;margin:25px 10px;}"
             + ".gallery img{width:300px;height:200px;object-fit:cover;border-radius:14px;box-shadow:0 3px 12px rgba(0,0,0,.15);}"
             + "a{color:#c62828;}</style>";
    }

    String warning() {
        return "<div class='warn'><b>⚠️ Beware of Fraud</b><br>"
             + "BloodPoint is completely free and never asks for money. "
             + "Blood donation is voluntary and free of cost. "
             + "If anyone asks you for money in the name of blood or BloodPoint, it is a fraud. Do not pay.</div>";
    }

    String about() {
        return "<div class='about'>"
             + "<i>I made BloodPoint because helping people makes me happy. "
             + "If this website helps even one patient find a donor in time, it has done its job.</i>"
             + "<br><br><b>~Mohammed Akbar Kittur</b></div>";
    }

    String codes() {
        return "<select class='code' name='code' required>"
             + "<option value='+1'>USA +1</option>"
             + "<option value='+1'>Canada +1</option>"
             + "<option value='+44'>UK +44</option>"
             + "<option value='+60'>Malaysia +60</option>"
             + "<option value='+61'>Australia +61</option>"
             + "<option value='+65'>Singapore +65</option>"
             + "<option value='+91' selected>India +91</option>"
             + "<option value='+92'>Pakistan +92</option>"
             + "<option value='+94'>Sri Lanka +94</option>"
             + "<option value='+880'>Bangladesh +880</option>"
             + "<option value='+965'>Kuwait +965</option>"
             + "<option value='+966'>Saudi Arabia +966</option>"
             + "<option value='+968'>Oman +968</option>"
             + "<option value='+971'>UAE +971</option>"
             + "<option value='+974'>Qatar +974</option>"
             + "<option value='+977'>Nepal +977</option>"
             + "</select> ";
    }

    int digits(String code) {
        return switch (code) {
            case "+94", "+971", "+966", "+61" -> 9;
            case "+974", "+965", "+968", "+65" -> 8;
            default -> 10;
        };
    }

    String card(Map<String, Object> p) {
        return "<div class='card'><b>" + p.get("NAME") + "</b><br>" + p.get("BLOOD_GROUP")
             + "<br>Mobile: " + p.get("MOBILE") + "<br>City: " + p.get("CITY") + "</div>";
    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, World!";
    }
    @GetMapping("/hello/{name}")
    public String sayHelloTo(@PathVariable String name) {
        return "Hello, " + name + "!";
    }
    @GetMapping("/")
    public String home() {
        return style()
             + "<h1>BloodPoint</h1>"
             + "<img class='hero' src='https://images.unsplash.com/photo-1615461066841-6116e61058f4?w=1600&auto=format&fit=crop'>"
             + "<p class='tag'><b>Connecting Donors. Saving Lives.</b></p>"
             + "<p class='sub'>A Voluntary Blood Donor Registry for Hospitals and Patients in Need</p>"
             + "<p class='sub'><i>Every blood donation is a gift of life.</i></p>"
             + warning()
             + "<p><a class='btn' href='/register'>Register as a Donor</a></p>"
             + "<p style='font-size:14px;'><a href='/remove'>Already Registered? Update Your Details</a>"
             + " &nbsp;|&nbsp; <a href='/help'><b>Help: How to Use</b></a></p>"
             + "<h2>Select your blood group</h2>"
             + "<div>"
             + "<a href='/donor/A Positive'><button class='group'>A+</button></a> "
             + "<a href='/donor/B Positive'><button class='group'>B+</button></a> "
             + "<a href='/donor/O Positive'><button class='group'>O+</button></a>"
             + "<a href='/donor/AB Positive'><button class='group'>AB+</button></a><br> "
             + "<a href='/donor/A Negative'><button class='group'>A-</button></a> "
             + "<a href='/donor/B Negative'><button class='group'>B-</button></a> "
             + "<a href='/donor/AB Negative'><button class='group'>AB-</button></a> "
             + "<a href='/donor/O Negative'><button class='group'>O-</button></a>"
             + "</div>"
             + "<h2>Every Drop Counts</h2>"
             + "<div class='gallery'>"
             + "<img src='https://images.unsplash.com/photo-1579154204601-01588f351e67?w=800&auto=format&fit=crop'>"
             + "<img src='https://images.unsplash.com/photo-1584515933487-779824d29309?w=800&auto=format&fit=crop'>"
             + "<img src='https://images.unsplash.com/photo-1631815589968-fdb09a223b1e?w=800&auto=format&fit=crop'>"
             + "</div>"
             + about();
    }
    @GetMapping("/help")
    public String help() {
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>How to Use BloodPoint</h2>"
             + warning()
             + "<div class='help'><b>🩸 What does BloodPoint do?</b>"
             + "<p>BloodPoint does not take or give blood. It only helps you find a donor quickly.</p>"
             + "<p>Without it, a patient's family spends hours calling people, most of whom have a different blood group.</p>"
             + "<p>On BloodPoint, tap the blood group you need and the mobile numbers of donors of that group appear at once.</p></div>"
             + "<div class='help'><b>🩸 If you want to donate blood</b>"
             + "<ol><li>Tap <b>Register as a Donor</b> on the home page.</li>"
             + "<li>Write your full name.</li>"
             + "<li>Select your blood group.</li>"
             + "<li>Select your country and write your mobile number.</li>"
             + "<li>Write your city and tap <b>Register</b>.</li></ol>"
             + "Your name is now saved. When someone needs your blood group, they can call you.</div>"
             + "<div class='help'><b>❤️ If you need blood</b>"
             + "<ol><li>On the home page, tap the blood group you need, for example <b>A+</b>.</li>"
             + "<li>Select your city and tap <b>Search</b>, or leave it on All Cities.</li>"
             + "<li>Donors of that group will appear with their mobile numbers.</li>"
             + "<li>Call the donor and tell them the hospital name and how much blood is needed.</li></ol>"
             + "If no donor appears, try All Cities, or ask family and friends to register.</div>"
             + "<div class='help'><b>🏥 Where will you donate blood?</b>"
             + "<p>You will donate at the hospital where the patient is admitted, in its blood bank.</p>"
             + "<ol><li>The patient's family will call you and tell you the hospital name.</li>"
             + "<li>At the blood bank, a small test checks your blood group and hemoglobin.</li>"
             + "<li>If everything is fine, one bottle of blood is taken in about 10 minutes.</li>"
             + "<li>Your blood is tested and given to the patient.</li></ol>"
             + "BloodPoint only connects you with the patient. Blood is always donated at a hospital or blood bank.</div>"
             + "<div class='help'><b>✏️ To change or remove your details</b>"
             + "<ol><li>Tap <b>Already Registered? Update Your Details</b> on the home page.</li>"
             + "<li>Enter the mobile number you registered with.</li>"
             + "<li>Tap <b>Update Details</b> to change your name, group or city.</li>"
             + "<li>Tap <b>Remove My Registration</b> to delete your name completely.</li></ol></div>"
             + "<div class='help'><b>⚠️ Please remember</b>"
             + "<ul><li>Register only with your own correct mobile number.</li>"
             + "<li>You can donate blood again only after 3 months.</li>"
             + "<li>BloodPoint only connects donors and patients. Always donate at a hospital or blood bank.</li></ul></div>"
             + "<p><a href='/'>Back to Home</a></p>"
             + about();
    }
    @GetMapping ("/donor/{group}")
    public String donor(@PathVariable String group,
                        @RequestParam(required = false) String city) {
        List<Map<String, Object>> list;
        if (city == null || city.isBlank()) {
            list = db.queryForList(
                "SELECT * FROM donors WHERE blood_group = ?", group);
            city = "";
        } else {
            list = db.queryForList(
                "SELECT * FROM donors WHERE blood_group = ? AND city = ?",
                group, city);
        }
        List<String> cities = db.queryForList(
            "SELECT DISTINCT city FROM donors WHERE blood_group = ? ORDER BY city",
            String.class, group);
        String options = "<option value=''>All Cities</option>";
        for (String c : cities) {
            options += "<option" + (c.equals(city) ? " selected" : "") + ">" + c + "</option>";
        }
        String html = style() + "<h1>BloodPoint</h1>"
             + "<h2>" + group + " Donors</h2>"
             + "<form action='/donor/" + group + "'>"
             + "<select name='city'>" + options + "</select> "
             + "<button class='submit' type='submit'>Search</button>"
             + "</form>";
        for (Map<String, Object> p : list) {
            html += card(p);
        }
        if (list.isEmpty()) {
            html += "<p>No registered donors found.</p>";
        }
        return html + "<p><a href='/'>Back to Home</a></p>";
    }
    @GetMapping("/register")
    public String register() {
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>Register as a Donor</h2>"
             + "<form action='/save'>"
             + "<p>Full Name<br><input name='name' required></p>"
             + "<p>Blood Group<br><select name='group' required>"
             + "<option value='' selected>Select Blood Group</option>"
             + "<option>A Positive</option>"
             + "<option>A Negative</option>"
             + "<option>B Positive</option>"
             + "<option>B Negative</option>"
             + "<option>O Positive</option>"
             + "<option>O Negative</option>"
             + "<option>AB Positive</option>"
             + "<option>AB Negative</option>"
             + "</select></p>"
             + "<p>Mobile Number<br>" + codes()
             + "<input class='num' name='mobile' type='tel' pattern='[0-9]{8,10}' maxlength='10' title='Enter your mobile number without country code' required></p>"
             + "<p>City<br><input name='city' required></p>"
             + "<p class='sub'>Your name, blood group, mobile number and city will be visible<br>to people searching for donors on BloodPoint.</p>"
             + "<p><button class='submit' type='submit'>Register</button></p>"
             + "</form>"
             + "<p><a href='/'>Back to Home</a></p>";
    }
    @GetMapping("/remove")
    public String remove() {
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>Update Your Details</h2>"
             + "<p class='sub'>Enter your registered mobile number</p>"
             + "<form action='/update'>"
             + "<p>Mobile Number<br>" + codes()
             + "<input class='num' name='mobile' type='tel' pattern='[0-9]{8,10}' maxlength='10' required></p>"
             + "<p><button class='submit' type='submit'>Update Details</button> "
             + "<button class='submit' type='submit' formaction='/delete'>Remove My Registration</button></p>"
             + "</form>"
             + "<p><a href='/'>Back to Home</a></p>";
    }
    @GetMapping("/save")
    public String save(@RequestParam String name, @RequestParam String group,
                       @RequestParam(required = false) String code,
                       @RequestParam String mobile, @RequestParam String city) {
        if (code != null && !mobile.matches("[0-9]{" + digits(code) + "}")) {
            return style() + "<h1>BloodPoint</h1>"
                 + "<h2>Invalid Mobile Number</h2>"
                 + "<p>For " + code + ", please enter exactly " + digits(code) + " digits.</p>"
                 + "<p><a href='/register'>Try Again</a></p>";
        }
        String full = (code == null ? "" : code) + mobile;
        if (!full.matches("\\+[0-9]{8,15}")) {
            return style() + "<h1>BloodPoint</h1>"
                 + "<h2>Invalid Mobile Number</h2>"
                 + "<p>Please select your country and enter a correct mobile number.</p>"
                 + "<p><a href='/register'>Try Again</a></p>";
        }
        db.update("DELETE FROM donors WHERE mobile = ?", full);
        db.update("INSERT INTO donors VALUES (?, ?, ?, ?)", name, group, full, city);
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>Thank You, " + name + "!</h2>"
             + "<p>You have been registered as a " + group + " blood donor.</p>"
             + "<p><a href='/'>Back to Home</a></p>";
    }
    @GetMapping("/update")
    public String update(@RequestParam String code, @RequestParam String mobile) {
        String full = code + mobile;
        List<Map<String, Object>> list = db.queryForList(
            "SELECT * FROM donors WHERE mobile = ?", full);
        if (!list.isEmpty()) {
            Map<String, Object> p = list.get(0);
            return style() + "<h1>BloodPoint</h1>"
                 + "<h2>Update Your Details</h2>"
                 + "<form action='/save'>"
                 + "<p>Full Name<br><input name='name' value='" + p.get("NAME") + "' required></p>"
                 + "<p>Blood Group<br><input name='group' value='" + p.get("BLOOD_GROUP") + "' required></p>"
                 + "<p>Mobile Number<br><input name='mobile' value='" + p.get("MOBILE") + "' required></p>"
                 + "<p>City<br><input name='city' value='" + p.get("CITY") + "' required></p>"
                 + "<p><button class='submit' type='submit'>Save Changes</button></p>"
                 + "</form>"
                 + "<p><a href='/'>Back to Home</a></p>";
        }
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>Mobile number not found</h2>"
             + "<p><a href='/remove'>Try Again</a></p>";
    }
    @GetMapping("/delete")
    public String delete(@RequestParam String code, @RequestParam String mobile) {
        db.update("DELETE FROM donors WHERE mobile = ?", code + mobile);
        return style() + "<h1>BloodPoint</h1>"
             + "<h2>Registration Removed</h2>"
             + "<p>Your details have been removed.</p>"
             + "<p><a href='/'>Back to Home</a></p>";
    }
    @GetMapping("/admin")
    public String admin(@RequestParam(required = false) String pass) {
        if (!"akbar123".equals(pass)) {
            return style() + "<h1>BloodPoint</h1>"
                 + "<h2>Admin Login</h2>"
                 + "<form action='/admin'>"
                 + "<p>Password<br><input type='password' name='pass'></p>"
                 + "<p><button class='submit' type='submit'>Open</button></p>"
                 + "</form>"
                 + "<p><a href='/'>Back to Home</a></p>";
        }
        List<Map<String, Object>> list = db.queryForList("SELECT * FROM donors");
        String html = style() + "<h1>BloodPoint</h1>"
             + "<h2>All Registered Donors (" + list.size() + ")</h2>";
        for (Map<String, Object> p : list) {
            html += card(p);
        }
        if (list.isEmpty()) {
            html += "<p>No donors yet.</p>";
        }
        return html + "<p><a href='/'>Back to Home</a></p>";
    }
}