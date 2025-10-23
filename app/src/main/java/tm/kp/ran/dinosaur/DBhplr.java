package tm.kp.ran.dinosaur;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;


public class DBhplr extends SQLiteOpenHelper {

    SQLiteDatabase sq;
    public DBhplr( Context context) {
        super(context, "batman.db", null, 1);
        sq=getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table joker (Mobile text, Name text, Email text ,Location text, Password text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void savedata (String mobile, String name, String email, String location, String password){

        ContentValues cv = new ContentValues();

        cv.put("Password", password);
        cv.put("Location", location);
        cv.put("Mobile", mobile);
        cv.put("Name", name);
        cv.put("Email", email);

        sq.insert("joker", null, cv);
    }

    public String retrivepassword(String mobile){

        String password = "";

        Cursor c = sq.query("joker", null, "Mobile=?", new String[]{mobile}, null, null, null);

        c.moveToFirst();

        if (c.getCount()<1){
            return "no data";
        }

        password =  c.getString(c.getColumnIndex("Password"));

        return password ;

    }

    public String retrivedata(String mobile) {

        String data = "";

        Cursor c = sq.query("joker", null, "Mobile=?", new String[]{mobile}, null, null, null);

        c.moveToFirst();

        if (c.getCount()<1){
            return "no data";
        }

        data =  c.getString(c.getColumnIndex("Name")) +
                "\n" + c.getString(c.getColumnIndex("Email"))
                + "\n" + c.getString(c.getColumnIndex("Location")) + "\n";

        return data;

    }

}
