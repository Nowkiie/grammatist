package grammatist;

public class Divider {
	
	/**
	 * Метод для преобразования строки в набор слов
	 * @param str - строка текста
	 * @return String[] - набор символов
	 */
	public String[] getWords(String str) {
		String[] words = str.split("\\s+");
		return words;
	}
}
