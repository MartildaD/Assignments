
    import java.time.LocalDateTime;

    public class Entry {
        private int identificationNumber;
        private String title;
        private String body;
        private LocalDateTime dateCreated;

        public Entry(int id, String title, String body) {
            this.identificationNumber = id;
            this.title = title;
            this.body = body;
            this.dateCreated = LocalDateTime.now();
        }

        public int getId() {
            return identificationNumber;
        }

        public String getTitle() {
            return title;
        }

        public String getBody() {
            return body;
        }

        public LocalDateTime getDateCreated() {
            return dateCreated;
        }
    }

