//public class prak {
//    import java.util.*;
//    import java.util.stream.Collectors;
//    public class NewsPortal {
//        private ArrayList<News> newsList;
//        public NewsPortal() {
//            newsList = new ArrayList<>();    }
//        public void addNews(News news) {
//            newsList.add(news);    }
//        public News findNewsByTitle(String title) {
//            return newsList.stream()
//                    .filter(news -> news.getTitle().equals(title))
//                    .findFirst()
//                    .orElseThrow(() -> new NoSuchElementException("News not found"));
//        }
//        public boolean removeNewsByTitle(String title) {
//            try {
//            News news = findNewsByTitle(title);
//            return newsList.remove(news);
//        } catch (NoSuchElementException e) {
//                System.out.println(e.getMessage());
//            return false;        }
//        }
//        public int countNewsByAuthor(String author) {
//            return (int) newsList.stream()
//                    .filter(news -> news.getAuthor().equals(author))
//                    .count();    }
//
//        public void removeDuplicateTitles() {
//            Set<String> seenTitles = new HashSet<>();
//            newsList.removeIf(news -> !seenTitles.add(news.getTitle()));    }
//
//        public void capitalizeFirstWords() {
//            newsList.forEach(news -> news.setText(capitalizeSentences(news.getText())));
//        }
//        private String capitalizeSentences(String text) {
//            String[] sentences = text.split("(?<=\\.\\s)");
//            StringBuilder updatedText = new StringBuilder();
//            for (String sentence : sentences) {
//                if (!sentence.trim().isEmpty()) {updatedText.append(Character.toUpperCase(sentence.trim().charAt(0)))
//                        .append(sentence.trim().substring(1))
//                        .append(" ");
//                }
//            }
//            return updatedText.toString().trim();    }
//
//        public void displayNewsByAuthor() {
//            newsList.stream()
//                    .sorted(Comparator.comparing(News::getAuthor))
//                    .forEach(System.out::println);
//        }}
//}
