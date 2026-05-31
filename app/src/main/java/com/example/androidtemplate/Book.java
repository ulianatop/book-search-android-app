// Uliana Topilina
// This class stores book info

package com.example.androidtemplate;
import java.io.Serializable;

import com.google.gson.annotations.SerializedName;

public class Book implements Serializable
{
    // Match the "title" in JSON
    @SerializedName("title")
    private String title;

    // Match the "author_name" in JSON
    @SerializedName("author_name")
    private String[] authorName;

    // Match the "cover_i" in JSON
    @SerializedName("cover_i")
    private int coverId;

    public String getTitle()
    {
        return title;
    }

    public String[] getAuthorName()
    {
        return authorName;
    }

    public int getCoverId()
    {
        return coverId;
    }
}

