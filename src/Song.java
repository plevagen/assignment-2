class Song extends LibraryItem{
    private Artist artist;
    private int duration;

    public Song(String title, Artist artist, int duration){
        super(title);
        this.artist = artist;
        this.duration = duration;
    }

    public Artist getArtist(){
        return artist;
    }

    @Override
    public void play(){
        System.out.println("Now playing" + getTitle() + "by " + artist.getName());
    }

    @Override
    public String toString(){
        return super.toString() + "| Artist" + artist + "| Duration" + duration + "s";
    }
}