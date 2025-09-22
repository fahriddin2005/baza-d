//public class News {
//        private String title;
//        private String author;
//        private String text;
//
//        public News(String title, String author, String text) {
//            this.title = title;
//            this.author = author;
//            this.text = text;
//        }
//
//        public String getTitle() {
//            return title;
//        }
//
//        public String getAuthor() {
//            return author;
//        }
//
//        public String getText() {
//            return text;
//        }
//
//        public void setTitle(String title) {
//            this.title = title;
//        }
//
//        public void setAuthor(String author) {
//            this.author = author;
//        }
//
//        public void setText(String text) {
//            this.text = text;
//        }
//
//    }
//    public class Article extends News {
//        private String photoUrl;
//
//        public Article(String title, String author, String text, String photoUrl) {
//            super(title, author, text);
//            this.photoUrl = photoUrl;
//        }
//
//        public String getPhotoUrl() {
//            return photoUrl;
//        }
//
//        public void setPhotoUrl(String photoUrl) {
//            this.photoUrl = photoUrl;
//        }
//    }
//    public class Note extends News {
//        private String category;
//
//        public Note(String title, String author, String text, String category) {
//            super(title, author, text);
//            this.category = category;
//        }
//
//        public String getCategory() {
//            return category;
//        }
//
//        public void setCategory(String category) {
//            this.category = category;
//        }
//    }
//import java.util.*;
//import java.util.stream.Collectors;
//    public class NewsPortal {
//        private ArrayList<News> newsList;
//
//        public NewsPortal() {
//            newsList = new ArrayList<>();
//        }
//
//        public void addNews(News news) {
//            `newsList.add(news);
//        }
//
//        public News findNewsByTitle(String title) {
//            return newsList.stream()
//                    .filter(news -> news.getTitle().equals(title))
//                    .findFirst()
//                    .orElseThrow(() -> new NoSuchElementException("News not found"));
//        }
//
//        public boolean removeNewsByTitle(String title) {
//            try {
//                News news = findNewsByTitle(title);
//                return newsList.remove(news);
//            } catch (NoSuchElementException e) {
//                System.out.println(e.getMessage());
//                return false;
//            }
//        }
//
//
//        public int countNewsByAuthor(String author) {
//            return (int) newsList.stream()
//                    .filter(news -> news.getAuthor().equals(author))
//                    .count();
//        }
//
//
//        public void removeDuplicateTitles() {
//            Set<String> seenTitles = new HashSet<>();
//            newsList.removeIf(news -> !seenTitles.add(news.getTitle()));
//        }
//
//
//        public void capitalizeFirstWords() {
//            newsList.forEach(news -> news.setText(capitalizeSentences(news.getText())));
//        }
//
//        private String capitalizeSentences(String text) {
//            String[] sentences = text.split("(?<=\\.\\s)");
//            StringBuilder updatedText = new StringBuilder();
//            for (String sentence : sentences) {
//                if (!sentence.trim().isEmpty()) {
//                    updatedText.append(Character.toUpperCase(sentence.trim().charAt(0)))
//                            .append(sentence.trim().substring(1))
//                            .append(" ");
//                }
//            }
//            private String capitalizeSentences(String text){
//                String[] sentences = text.split();
//                StringBuilder updatedText = new StringBuilder();
//                for(String sentence : sentences){
//                    if(!sentence.trim().isEmpty()){
//                        updatedText.append(Character.toUpperCase(sentence.trim().charAt(0)))
//                                .append(sentence.trim().substring(1))
//                                .append();
//                    }
//                }
//            return updatedText.toString().trim();
//        }
//
//
//        public void displayNewsByAuthor() {
//            newsList.stream()
//                    .sorted(Comparator.comparing(News::getAuthor))
//                    .forEach(System.out::println);
//        }
//    }
//}
