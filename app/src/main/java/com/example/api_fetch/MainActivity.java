package com.example.api_fetch;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    String postRequestCallUrl = "https://jsonplaceholder.typicode.com/posts";
    String url = "https://jsonplaceholder.typicode.com/posts/2";
    String urlWithList = "https://jsonplaceholder.typicode.com/posts/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        //Get methods
        /*  JSON OBJECT EXAMPLE
//        RequestQueue queue = Volley.newRequestQueue(this);
//        JsonObjectRequest request = new JsonObjectRequest(
//                Request.Method.GET, url, null, new Response.Listener<JSONObject>() {
//            @Override
//            public void onResponse(JSONObject jsonObject) {
//                Log.d("APICALLING", "onResponse: "+ jsonObject.toString());
//                try {
//                   String title = jsonObject.getString("title");
//                   String body = jsonObject.getString("body");
//                   String id = jsonObject.getString("id");
//                    Log.d("TAG", "onResponse: \n"+ title +"\n" +body + "\n" +id );
//                } catch (JSONException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }, new Response.ErrorListener() {
//            @Override
//            public void onErrorResponse(VolleyError volleyError) {
//
//            }
//        });
//        queue.add(request);
*/

        /* Json Array Request get method
        RequestQueue queue = Volley.newRequestQueue(this);
        JsonArrayRequest request =  new JsonArrayRequest(
                Request.Method.GET, urlWithList, null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {

                for(int i =1 ;i<jsonArray.length();i++){
                    try {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        Log.d("TAG", "onResponse: " + id);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {

            }
        });
        queue.add(request);
         */


        RequestQueue queue = Volley.newRequestQueue(this);
        //1.[Param] -> API method
        //2.[Param] -> API url
        //3.[Param] -> Data that needs to be sent for Post request. -> Refs data_to_send
        //4.[Param] -> Success Listener
        //5.[Param] -> Error Listener

        JSONObject data_to_send = new JSONObject();
        try {
            data_to_send.put("title","My title value");
            data_to_send.put("body","My descirption.....");
            data_to_send.put("userId","3");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }


        JsonObjectRequest  postRequest = new JsonObjectRequest(Request.Method.POST, postRequestCallUrl, data_to_send, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                Log.d("Post Req success", "onResponse: " + jsonObject.toString()) ;

            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                Log.d("Post Req error", "onResponse: " + volleyError.toString()) ;

            }
        });
        queue.add(postRequest);
    }

}


