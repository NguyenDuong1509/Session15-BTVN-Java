    package Ss15Rikke.LT1.model;

    import java.util.ArrayList;
    import java.util.Locale;

    public class MovieManager <T extends Movie> {
        private ArrayList<T> movieList = new ArrayList<>();

        public void addMovie(T movie) {
            movieList.add(movie);
            System.out.println("Thêm phim thành công!");
        }

        public void updateMovie(String id,T newMovie) {
            for(int i = 0; i < movieList.size() ; i++) {
                if(movieList.get(i).getId().equalsIgnoreCase(id)) {
                    movieList.set(i,newMovie);
                    System.out.println("Cập nhật phim thành công!");
                }
            }
            System.out.println("Không tìm thấy phim với id: " +id);
        }
        public void deleteMovie(String id) {
            for(Movie m  : movieList) {
                if(m.getId().equalsIgnoreCase(id)) {
                    movieList.remove(m);
                    System.out.println("Xóa phim thành công!");
                    return;
                }
            }
            System.out.println("Không tìm thấy id phim!");
        }

        public void displayMoivie() {
            if(movieList.isEmpty()) {
                System.out.println("Danh sách trống!");
                return;
            }
            for(Movie movie : movieList) {
                movie.show();
            }
        }
        public void searchMovie(String title) {
            boolean find = false;

            for(Movie m : movieList) {
                if(m.getTitle().toLowerCase().contains(title.toLowerCase())){
                m.show();
                find = true;
                }
            }
            if(!find) {
                System.out.println("Không tìm thấy phim!");
            }
        }
        public void filterMovie(Double minrating) {
            boolean find = false;
            for(Movie m : movieList) {
                if(m.getRating() > minrating) {
                    m.show();
                    find = true;
                }
            }
            if(!find) {
                System.out.println("Không tìm thấy phim phù hợp!");
            }
        }
        public boolean isEmpty() {
            return movieList.isEmpty();
        }
    }
