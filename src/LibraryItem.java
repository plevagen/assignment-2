import java.util.*;

abstract class LibraryItem{
    private String title;

    public LibraryItem(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public abstract void play();

    @Override
    public String toString(){
        return "Title: " + title;
    }

    @Override
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        if(o == null || getClass() != o.getClass()){
            return false;
        }
        LibraryItem that = (LibraryItem) o;
        return Objects.equals(title, that.title);
    }

    @Override
    public int hashCode(){
        return Objects.hash(title);
    }
}