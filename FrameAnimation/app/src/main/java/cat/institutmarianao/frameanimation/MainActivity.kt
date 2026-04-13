package cat.institutmarianao.frameanimation

import android.graphics.drawable.AnimationDrawable
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var imageView = findViewById<ImageView>(R.id.imageView)
        imageView.setBackgroundResource(R.drawable.animation_list)

        val animationDrawable = imageView.getBackground() as AnimationDrawable
        animationDrawable.start()
    }
}