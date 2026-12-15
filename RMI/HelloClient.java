import java.rmi.*;
import java.rmi.server.*;

public class HelloClient {
	public static void main(String[] args) {
		// System.setProperty("java.security.policy","file./security.policy");

		try {
			IHello hello = (IHello) Naming.lookup("rmi://127.0.0.1:2030/ABC");
			System.out.println(hello.say());
		} catch (Exception e) {
			System.out.println("HelloClient exception: " + e);
		}
	}
}