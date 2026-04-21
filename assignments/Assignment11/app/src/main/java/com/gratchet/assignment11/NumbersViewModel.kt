package com.gratchet.assignment11

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.sqrt

class NumbersViewModel : ViewModel() {
    // Why represent the empty space as 0 instead of null or a separate empty state? How does this
    // choice affect the rest of the code?
    private val winNumbers = listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)
    private val _numbers = mutableStateListOf<Int>(0, 1, 2, 3, 4, 5, 6, 7, 8)
    val numbers: List<Int> get() = _numbers

    private val _isSolved = mutableStateOf(false)
    val isSolved: Boolean get() = _isSolved.value

    private val _moves = mutableStateOf(0)
    val moves: Int get() = _moves.value

    // What prevents invalid moves (e.g., moving a tile that isn't adjacent to the empty space)?
    // Where should this validation logic live?
    fun tryMove(index: Int, deltaX: Float, deltaY: Float) {
        if (sqrt(deltaX * deltaX + deltaY * deltaY) > 40 && !isSolved) {
            val emptyCoords = Pair(_numbers.indexOf(0) % 3, _numbers.indexOf(0) / 3)
            val selectedCoords = Pair(index % 3, index / 3)
            if (
                //Each line checks if adjacent by seeing if the differences in one coordinate is 1 and the other is 0
                //Then it checks if the swipe gesture is mostly up, down, left, or right, based on axis dominance and positive vs negative signs in the delta
                (emptyCoords.first - selectedCoords.first == 1 && emptyCoords.second == selectedCoords.second && deltaX > 0 && deltaX > abs(deltaY)) ||
                (emptyCoords.first - selectedCoords.first == -1 && emptyCoords.second == selectedCoords.second && deltaX < 0 && abs(deltaX) > abs(deltaY)) ||
                (emptyCoords.second - selectedCoords.second == 1 && emptyCoords.first == selectedCoords.first && deltaY > 0 && deltaY > abs(deltaX)) ||
                (emptyCoords.second - selectedCoords.second == -1 && emptyCoords.first == selectedCoords.first && deltaY < 0 && abs(deltaY) > abs(deltaX))
            ) {
                _numbers[_numbers.indexOf(0)] = _numbers[index]
                _numbers[index] = 0
                _moves.value++
                detectWin()
            }
        }
    }

    private fun detectWin() {
        if (_numbers.toList() == winNumbers) {
            _isSolved.value = true
        }
    }

    fun newPuzzle() {
        _isSolved.value = false
        _moves.value = 0
        var isSolvable = false
        while (!isSolvable) {
            _numbers.shuffle()
            var inversions = 0
            for (i in 0..7) {
                if (_numbers[i] != 0) {
                    for (j in i + 1..8) {
                        if (_numbers[j] != 0 && _numbers[i] > _numbers[j]) {
                            inversions++
                        }
                    }
                }
            }
            if (inversions % 2 == 0)
                isSolvable = true
        }
    }
}