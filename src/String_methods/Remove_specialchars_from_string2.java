package String_methods;

public class Remove_specialchars_from_string2 {

	public static void main(String[] args) {
		String s = "asbjkcq2746237rq3gdqwuk6ey@#$&*F%$#^&#$D";
		System.out.println(s.replaceAll("[^a-zA-Z0-9]", ""));

	}

}
