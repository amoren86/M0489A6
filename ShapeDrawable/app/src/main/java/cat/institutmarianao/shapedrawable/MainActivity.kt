package cat.institutmarianao.shapedrawable

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Typeface
import android.graphics.drawable.ShapeDrawable
import android.graphics.drawable.shapes.OvalShape
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(SimpleView(this))
    }

    private class SimpleView(context: Context) : View(context) {
        private val circle: ShapeDrawable = ShapeDrawable(OvalShape())

        init {
            isFocusable = true
            circle.paint.color = 0xff00ff00.toInt() // Hex for 0xFF00FF00 (Green)
        }

        override fun onDraw(canvas: Canvas) {
//            val posX = 10
//            val posY = 10
//            val width = 300
//            val height = 300
//
//            circle.setBounds(posX, posY, posX + width, posY + height)
//            circle.draw(canvas)
//
//            var paint = Paint().apply {
//                color = Color.BLUE
//                strokeWidth = 8f
//                style = Paint.Style.STROKE
//            }
//
//            canvas.drawCircle(150f,450f,100f,paint)

            var path = Path().apply {
                addCircle(150f,150f,100f,Path.Direction.CCW)
            }

            canvas.drawColor(Color.WHITE)

            var paint = Paint().apply {
                color = Color.BLUE
                strokeWidth = 8f
                style = Paint.Style.STROKE
            }
            canvas.drawPath(path,paint)

            paint.strokeWidth = 1f
            paint.style = Paint.Style.FILL
            paint.textSize = 20f
            paint.typeface = Typeface.SANS_SERIF
            canvas.drawTextOnPath("Desarrollo de aplicaciones móviles con Android",path,0f,40f,paint)
        }
    }
}