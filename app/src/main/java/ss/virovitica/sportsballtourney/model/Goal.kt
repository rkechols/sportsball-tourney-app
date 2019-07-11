package ss.virovitica.sportsballtourney.model

import com.kizitonwose.time.Interval
import com.kizitonwose.time.Second

data class Goal(val time: Interval<Second>, val scoringPlayerID: String)