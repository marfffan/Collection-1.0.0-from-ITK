public static void main(String[] args) {
    // Для примера поменяю регистр
    String[] words = {"hello", "world", "java", "stream"};
    String[] upperWords = ArrayMapper.arrayMapping(words, String::toUpperCase);
    System.out.println("Строки в верхний регистр: " + Arrays.toString(upperWords));
}
