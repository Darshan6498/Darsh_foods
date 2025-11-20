import java.util.Scanner;

import com.tap.DAOimpl.DAOUserImpl;
import com.tap.dao.UserDAO;
import com.tap.model.User;

public class Launch {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter nem");
		String name=sc.next();
		System.out.println("enter pass");
		String password=sc.next();
		System.out.println("enter email");
		String email=sc.next();
		System.out.println("enter phone");
		String phone=sc.next();
		System.out.println("enter address");
		String address=sc.next();
		System.out.println("enter role");
		String role=sc.next();
		
		User user=new User( name, password, email, phone, address, role);
		
		UserDAO impl=new DAOUserImpl();
		impl.addUser(user);
		
		sc.close();
		
	}

}
