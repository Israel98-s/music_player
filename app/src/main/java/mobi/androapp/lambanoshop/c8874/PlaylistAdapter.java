package mobi.androapp.lambanoshop.c8874;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class PlaylistAdapter extends BaseAdapter {
    
    private Context context;
    private ArrayList<Song> songs;
    private int currentPosition = -1;
    
    public PlaylistAdapter(Context context, ArrayList<Song> songs) {
        this.context = context;
        this.songs = songs;
    }
    
    public void setCurrentPosition(int position) {
        this.currentPosition = position;
    }
    
    @Override
    public int getCount() {
        return songs.size();
    }
    
    @Override
    public Object getItem(int position) {
        return songs.get(position);
    }
    
    @Override
    public long getItemId(int position) {
        return position;
    }
    
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.playlist_item, parent, false);
            holder = new ViewHolder();
            holder.albumArt = convertView.findViewById(R.id.item_album_art);
            holder.songTitle = convertView.findViewById(R.id.item_song_title);
            holder.artistName = convertView.findViewById(R.id.item_artist_name);
            holder.duration = convertView.findViewById(R.id.item_duration);
            holder.playingIndicator = convertView.findViewById(R.id.playing_indicator);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        
        Song song = songs.get(position);
        holder.albumArt.setImageResource(song.getAlbumArt());
        holder.songTitle.setText(song.getTitle());
        holder.artistName.setText(song.getArtist());
        holder.duration.setText(song.getDuration());
        
        // Highlight current playing song
        if (position == currentPosition) {
            convertView.setBackgroundColor(context.getResources().getColor(R.color.current_song_background));
            holder.playingIndicator.setVisibility(View.VISIBLE);
            holder.songTitle.setTextColor(context.getResources().getColor(R.color.accent_color));
        } else {
            convertView.setBackgroundColor(context.getResources().getColor(android.R.color.transparent));
            holder.playingIndicator.setVisibility(View.GONE);
            holder.songTitle.setTextColor(context.getResources().getColor(android.R.color.white));
        }
        
        return convertView;
    }
    
    private static class ViewHolder {
        ImageView albumArt;
        TextView songTitle;
        TextView artistName;
        TextView duration;
        ImageView playingIndicator;
    }
    
    // Song class for the playlist
    public static class Song {
        private String title;
        private String artist;
        private String duration;
        private int albumArt;

        public Song(String title, String artist, String duration, int albumArt) {
            this.title = title;
            this.artist = artist;
            this.duration = duration;
            this.albumArt = albumArt;
        }

        public String getTitle() { return title; }
        public String getArtist() { return artist; }
        public String getDuration() { return duration; }
        public int getAlbumArt() { return albumArt; }
    }
}