package com.example.form

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.form.R
import java.text.SimpleDateFormat
import java.util.*

class FormActivity : AppCompatActivity() {
    // Khai báo các thành phần giao diện
    private lateinit var firstNameInput: EditText
    private lateinit var lastNameInput: EditText
    private lateinit var maleRadio: RadioButton
    private lateinit var femaleRadio: RadioButton
    private lateinit var birthdayInput: EditText
    private lateinit var selectButton: Button
    private lateinit var calendarView: CalendarView
    private lateinit var addressInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var agreeCheckbox: CheckBox
    private lateinit var registerButton: Button

    private var isCalendarVisible = false
    private val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
    }

    // Khởi tạo các thành phần giao diện
    private fun initViews() {
        firstNameInput = findViewById(R.id.FirstNameInput)
        lastNameInput = findViewById(R.id.LastNameInput)
        maleRadio = findViewById(R.id.Male)
        femaleRadio = findViewById(R.id.Female)
        birthdayInput = findViewById(R.id.BirthdayInput)
        selectButton = findViewById(R.id.button)
        addressInput = findViewById(R.id.editTextText4)
        emailInput = findViewById(R.id.editText)
        agreeCheckbox = findViewById(R.id.checkBox)
        registerButton = findViewById(R.id.button2)

        // Tạo CalendarView động
        createCalendarView()
    }

    // Tạo CalendarView động
    private fun createCalendarView() {
        // Tìm parent layout
        val parentLayout = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.rootConstraintLayout)

        calendarView = CalendarView(this).apply {
            id = View.generateViewId()
            visibility = View.GONE
            setBackgroundColor(Color.WHITE)
            layoutParams = androidx.constraintlayout.widget.ConstraintLayout.LayoutParams(
                androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.MATCH_PARENT,
                androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topToBottom = birthdayInput.id
                startToStart = birthdayInput.id
                endToEnd = androidx.constraintlayout.widget.ConstraintLayout.LayoutParams.PARENT_ID
                topMargin = 8
            }
        }

        parentLayout.addView(calendarView)
    }

    // Thiết lập sự kiện cho các thành phần giao diện
    private fun setupListeners() {
        // Xử lý nút Select
        selectButton.setOnClickListener {
            toggleCalendar()
        }

        // Xử lý chọn ngày
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance().apply {
                set(year, month, dayOfMonth)
            }
            birthdayInput.setText(dateFormat.format(calendar.time))
            birthdayInput.setBackgroundColor(Color.parseColor("#E9E9E9"))
            toggleCalendar()
        }

        // Xử lý nút Register
        registerButton.setOnClickListener {
            validateAndSubmit()
        }

        // Reset màu khi người dùng nhập
        setupInputListeners()
    }

    // Hiển thị hoặc ẩn CalendarView
    private fun toggleCalendar() {
        isCalendarVisible = !isCalendarVisible
        calendarView.visibility = if (isCalendarVisible) View.VISIBLE else View.GONE
        selectButton.text = if (isCalendarVisible) "Hide" else "Select"
    }

    // Xử lý sự kiện khi người dùng nhập
    private fun setupInputListeners() {
        val inputs = listOf(firstNameInput, lastNameInput, birthdayInput, addressInput, emailInput)
        inputs.forEach { input ->
            input.setOnFocusChangeListener { _, hasFocus ->
                if (hasFocus && input.text.toString().isNotEmpty()) {
                    input.setBackgroundColor(Color.parseColor("#E9E9E9"))
                }
            }
        }
    }

    // Kiểm tra và xử lý đăng ký
    private fun validateAndSubmit() {
        var isValid = true
        val redColor = Color.RED
        val defaultColor = Color.parseColor("#E9E9E9")

        // Kiểm tra First Name
        if (firstNameInput.text.toString().trim().isEmpty()) {
            firstNameInput.setBackgroundColor(redColor)
            Handler(Looper.getMainLooper()).postDelayed({
                firstNameInput.setBackgroundColor(defaultColor)
            }, 2000)
            isValid = false
        } else {
            firstNameInput.setBackgroundColor(defaultColor)
        }

        // Kiểm tra Last Name
        if (lastNameInput.text.toString().trim().isEmpty()) {
            lastNameInput.setBackgroundColor(redColor)
            Handler(Looper.getMainLooper()).postDelayed({
                lastNameInput.setBackgroundColor(defaultColor)
            }, 2000)
            isValid = false
        } else {
            lastNameInput.setBackgroundColor(defaultColor)
        }

        // Kiểm tra Gender
        if (!maleRadio.isChecked && !femaleRadio.isChecked) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Kiểm tra Birthday
        val birthdayText = birthdayInput.text.toString().trim()
        if (birthdayText.isEmpty() || birthdayText == "Birthday") {
            birthdayInput.setBackgroundColor(redColor)
            Handler(Looper.getMainLooper()).postDelayed({
                birthdayInput.setBackgroundColor(defaultColor)
            }, 2000)
            isValid = false
        } else {
            birthdayInput.setBackgroundColor(defaultColor)
        }

        // Kiểm tra Address
        val addressText = addressInput.text.toString().trim()
        if (addressText.isEmpty() || addressText == "Address") {
            addressInput.setBackgroundColor(redColor)
            Handler(Looper.getMainLooper()).postDelayed({
                addressInput.setBackgroundColor(defaultColor)
            }, 2000)
            isValid = false
        } else {
            addressInput.setBackgroundColor(defaultColor)
        }

        // Kiểm tra Email
        val emailText = emailInput.text.toString().trim()
        if (emailText.isEmpty() || emailText == "Email") {
            emailInput.setBackgroundColor(redColor)
            Handler(Looper.getMainLooper()).postDelayed({
                emailInput.setBackgroundColor(defaultColor)
            }, 2000)
            isValid = false
        } else {
            emailInput.setBackgroundColor(defaultColor)
        }

        // Kiểm tra Checkbox
        if (!agreeCheckbox.isChecked) {
            Toast.makeText(this, "Please agree to Terms of Use", Toast.LENGTH_SHORT).show()
            isValid = false
        }

        // Hiển thị kết quả
        if (isValid) {
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_LONG).show()
            // Xử lý đăng ký thành công
        } else {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_LONG).show()
        }
    }
}
