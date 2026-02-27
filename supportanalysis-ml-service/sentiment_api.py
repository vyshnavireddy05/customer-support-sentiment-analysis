from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from transformers import pipeline
import uvicorn

app = FastAPI(title="Customer Support Sentiment API")

# Load HuggingFace sentiment model
classifier = pipeline("sentiment-analysis")

# Request model
class SentimentRequest(BaseModel):
    message: str


@app.get("/")
def health_check():
    return {"status": "Sentiment API running"}


@app.post("/analyze")
def analyze_sentiment(data: SentimentRequest):
    try:
        message = data.message.strip()
        if not message:
            raise HTTPException(status_code=400, detail="Message cannot be empty")

        # Run model
        result = classifier(message)[0]
        label = result["label"].lower()      # positive / negative
        score = float(result["score"])      # 0.0 to 1.0

        # Convert to signed polarity (-1 to +1)
        polarity = score if label == "positive" else -score

        text = message.lower()

        # -----------------------------
        # Handle subtle / neutral phrases
        # -----------------------------
        if (
            ("not" in text and "bad" in text) or
            ("not" in text and "good" in text) or
            "okay" in text or
            "fine" in text or
            "average" in text or
            "could be better" in text
        ):
            polarity = 0.1 if polarity > 0 else -0.1

        # -----------------------------
        # Sentiment & Mood Mapping
        # -----------------------------
        if -0.3 <= polarity <= 0.3:
            sentiment = "neutral"
            mood = "Calm"

        elif polarity > 0.3:
            sentiment = "positive"
            if polarity > 0.8:
                mood = "Very Happy"
            elif polarity > 0.6:
                mood = "Happy"
            else:
                mood = "Satisfied"

        else:
            sentiment = "negative"
            if polarity < -0.8:
                mood = "Angry"
            elif polarity < -0.6:
                mood = "Very Frustrated"
            else:
                mood = "Frustrated"

        # Confidence calculation (0–100%)
        confidence = round(score * 100, 2)

        return {
            "sentiment": sentiment,
            "mood": mood,
            "polarity": round(polarity, 4),
            "confidence": confidence
        }

    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


if __name__ == "__main__":
    uvicorn.run("sentiment_api:app", host="0.0.0.0", port=8000, reload=True)