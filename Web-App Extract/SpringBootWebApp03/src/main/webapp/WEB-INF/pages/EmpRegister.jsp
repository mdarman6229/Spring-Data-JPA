
<html>
<head>
    <title>Welcome to App</title>
</head>
<body>
    <h2><center>WELCOME TO Registration Form ! </center></h2>
    <pre>
    <form action="register" method="POST">
         ID     : <input type="text" name="empId">
         NAME   : <input type="text" name="empName">
         SALARY : <input type="text" name="empSal">
        Password : <input type="password" name="empPwd">
        DEPT     :<select name="empDept">
                  <option value="DEV">DEV</option>
                  <option value="QA">QA</option>
                  <option value="BA">BA</option>
                  </select>
                  
        ADDRESS:  <textarea name="empAddr"></textarea> 
                  <input type="submit" value="CREATE">         
    </form>
    </pre>

</body>
</html>
