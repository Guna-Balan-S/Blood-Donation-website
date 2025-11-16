function addDonor() {
  const donor = {
    name: document.getElementById("name").value,
    bloodGroup: document.getElementById("blood").value,
    phone: document.getElementById("phone").value,
    city: document.getElementById("city").value
  };

  fetch("http://localhost:8080/donor/add", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(donor)
  })
    .then(res => {
      if (!res.ok) throw new Error('Network response was not ok');
      return res.json();
    })
    .then(data => alert("Donor Added Successfully!"))
    .catch(err => alert("Failed to add donor. Is backend running?"));
}

function searchDonor() {
  let group = document.getElementById("searchGroup").value.trim();
  if (!group) { alert('Enter a blood group like A+ or O-'); return; }

  fetch(`http://localhost:8080/donor/search/${encodeURIComponent(group)}`)
    .then(res => {
      if (!res.ok) throw new Error('Network response was not ok');
      return res.json();
    })
    .then(list => {
      let result = document.getElementById("result");
      result.innerHTML = "";
      if (!Array.isArray(list) || list.length === 0) {
        result.innerHTML = '<p>No donors found.</p>';
        return;
      }
      list.forEach(d => {
        result.innerHTML += `
          <div class='card'>
            <h3>${d.name}</h3>
            <p><b>Blood:</b> ${d.bloodGroup}</p>
            <p><b>Phone:</b> ${d.phone}</p>
            <p><b>City:</b> ${d.city}</p>
          </div>`;
      });
    })
    .catch(err => alert("Failed to search. Is backend running?"));
}
