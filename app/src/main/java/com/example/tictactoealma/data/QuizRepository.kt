package com.example.tictactoealma.data

import android.content.Context
import com.example.tictactoealma.data.QuizItem
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import java.util.Locale

class QuizRepository(private val context: Context) {

    fun loadQuiz(): List<QuizItem> {
        val quizList = mutableListOf<QuizItem>()

        val inputStream = context.assets.open("Quiz.xlsx")
        val workbook = XSSFWorkbook(inputStream)
        val sheetName =
            if (Locale.getDefault().language == "en") "Quiz_en"
            else "Quiz_fr"

        val sheet = workbook.getSheet(sheetName)

        for (row in sheet.drop(1)) { // skip header
            val question = row.getCell(0)?.stringCellValue ?: ""
            val answer = row.getCell(1)?.stringCellValue?.replace("\"", "") ?: ""

            quizList.add(QuizItem(question, answer.lowercase()))
        }

        workbook.close()
        return quizList
    }

    fun getRandomQuestion(): QuizItem {
        val list = loadQuiz()
        return list.random()
    }
}

