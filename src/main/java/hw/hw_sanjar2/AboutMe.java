package hw.hw_sanjar2;

public class AboutMe {
	public static void main(String[] args) {
		String name       = "Marie";
		int age 	      = 159;
		String city       = "Warsaw";
		float height      = (float)1.55;
		String favLang    = "Polish";
		char firstNameLet = 'M';
		boolean flag = false;
		// не обязательно, чтобы все обозначения были в одну строку
		// лучше String name = "Marie"; int age = 159;...
		// так как название полей могут длинными и совершенно разными
		System.out.println("""
			              Name = Marie
			               Age = 159
			              City = Warsaw
			            Height = 1.55
			Favourite language = Polish
			First name letter  = M
			Flag = false
        """);
		// попробуй вывести на экран, по мне первые 4 строки уходят сильно в право
		// также, если ты хочешь вывести на экран что-то с """,
		// то лучше создать отдельное поле String fullDescription = """ ... """
		// помимо этого, ты неправильно вывел данные
		// нужно было что-то по типу
		// System.out.println("Name = " + name), то есть, чтобы мы использовали
		// подсказка, посмотри, как работает System.out.printf(...) и используй для удобного
		// отображения данных
	}
}