package sungbinland.workout.domain

internal data class RoutineExercise(
  val targetSets: Int,
  val slotPosition: Int,
) {
  val key: String get() = slotPosition.toString()
}

private const val DEFAULT_SETS_PER_EXERCISE: Int = 4
internal const val EXERCISES_PER_DAY: Int = 4

internal fun dailyExercises(): List<RoutineExercise> =
  List(EXERCISES_PER_DAY) { position ->
    RoutineExercise(
      targetSets = when (position) {
        1 -> 5
        2, 3 -> 3
        else -> DEFAULT_SETS_PER_EXERCISE
      },
      slotPosition = position,
    )
  }
