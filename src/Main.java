void main() {
    String[] languages = new String[]{"Java", "Go", "PHP", "Js", "Java", "Js", "C#", "Java"};
    Map<String, Integer> result = WordCounter.countWords(languages);
    
    for (Map.Entry<String, Integer> entry : result.entrySet()) {
        System.out.println(entry.getKey() + "=" + entry.getValue());
    }
}
