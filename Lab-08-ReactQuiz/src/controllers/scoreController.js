export const calculateScore = (questions, Answers) => {
    if (!Array.isArray(questions) || !Answers) return 0; 

    let score = 0; 
    questions.forEach(function (q) {
        const chosen = Answers[q.id];
        if (chosen === undefined || chosen === null) return;
        
        const correctAnswer =  q.answers.find(function (a){
            return a.isCorrect;
        });

        if (correctAnswer && correctAnswer.answer === chosen) {
            score +=1;
    
        }
    });
    return score;
};

export function  countAnswered (answers){
    if (!answers) return 0; 
    return Object.values(answers).filter(function (v){
        return v !== undefined && v !== null && v !== ''
    
    }).length;
};

export function reset(){
    return 0;
}

export function buildScore(score, total){
    return 'Total score: ' + score + '/' + total;
}