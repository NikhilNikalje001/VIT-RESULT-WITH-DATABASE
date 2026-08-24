async function submitResult() {

    const data = {

        regNo: document.getElementById("regNo").value,
        name: document.getElementById("name").value,

        javaMse: parseFloat(document.getElementById("javaMse").value),
        javaEse: parseFloat(document.getElementById("javaEse").value),

        dbmsMse: parseFloat(document.getElementById("dbmsMse").value),
        dbmsEse: parseFloat(document.getElementById("dbmsEse").value),

        osMse: parseFloat(document.getElementById("osMse").value),
        osEse: parseFloat(document.getElementById("osEse").value),

        cnMse: parseFloat(document.getElementById("cnMse").value),
        cnEse: parseFloat(document.getElementById("cnEse").value)
    };

    const response = await fetch(
        "http://localhost:8080/api/student",
        {
            method:"POST",
            headers:{
                "Content-Type":"application/json"
            },
            body:JSON.stringify(data)
        });

    const result = await response.json();

    document.getElementById("result").innerHTML=
    `
    <h2>Result Generated</h2>

    <p>Total : ${result.total.toFixed(2)}</p>

    <p>Percentage : ${result.percentage.toFixed(2)}%</p>

    <p>Grade : ${result.grade}</p>
    `;
}