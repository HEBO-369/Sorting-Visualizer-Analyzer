
        let tl ;
        function dur(base) { return base / speedFactor; }
        async function startVisualizer() {
            const input = document.getElementById('arrayInput').value;
            let arr = [];
            arr = input.split(',').map(num => parseInt(num.trim())).filter(num => !isNaN(num));
            if (arr.length === 0) return;
            const container = document.getElementById('vizContainer');
            container.innerHTML = '';
            const maxVal = Math.max(...arr);
            arr.forEach((val) => {
                const wrapper = document.createElement('div');
                wrapper.className = 'item-wrapper';
                
                const bar = document.createElement('div');
                bar.className = 'bar';
                const targetHeight = (val / maxVal)*85; 
                bar.dataset.targetHeight = targetHeight;

                const numberLabel = document.createElement('div');
                numberLabel.className = 'number';
                numberLabel.innerText = val;

                wrapper.appendChild(bar);
                wrapper.appendChild(numberLabel);
                container.appendChild(wrapper);
                gsap.set(wrapper, { y: 50, opacity: 0 });
            });

            let animationSteps = [];
            try {
                const selectedAlgorithm = document.getElementById('algorithm').value;
                const response = await fetch(`http://localhost:8080/api/sort/${selectedAlgorithm}`, {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(arr)
                });
                
                animationSteps = await response.json();
            } catch (error) {  
                console.error('Error fetching animation steps:');
                return;
            }

            if (tl) tl.kill(); 
            tl = gsap.timeline();
            const wrappers = document.querySelectorAll('.item-wrapper');
            const bars = document.querySelectorAll('.bar');

            tl.to(wrappers, {
                y: 0,
                opacity: 1,
                duration: dur(0.5),
                stagger: 0.1,
                ease: "back.out(0.5)"
            })
            .to(bars, {
                height: (index, element) => `${element.dataset.targetHeight}%`,
                duration: dur(0.8),
                stagger: 0.1,
                ease: "power2.out"
            }, "-=0.3");

            animationSteps.forEach(step => {
                switch(step.type) {
                    case 'COMPARE':
                        Compare(tl, step.activeIndices[0], step.activeIndices[1]);
                        break;
                    case 'SWAP':
                        Swap(tl, step.activeIndices[0], step.activeIndices[1]);
                        break;
                    case 'MARK_SORTED':
                        MARK_SORTED(tl, step.activeIndices[0]);
                        break;
                    case 'ITERATE':
                        ITERATE(tl, step.activeIndices[0]);
                        break;
                    case 'MARK_MIN':
                        MARK_MIN(tl, step.activeIndices[0]);
                        break;
                    case 'MARK_PIVOT':
                        MARK_PIVOT(tl, step.activeIndices[0]);
                        break;
                    case 'SUBARRAY':
                        SUBARRAY(tl, step.activeIndices[0], step.activeIndices[1]);
                        break;
                    case 'SHIFT':
                        SHIFT(tl, step.activeIndices[0], step.activeIndices[1]);
                        break;
                    case 'OVERWRITE':
                        const newValue = step.arraySnapshot[step.activeIndices[0]];
                        OVERWRITE(tl, step.activeIndices[0], newValue, maxVal);
                        break;
                }
            });
                if(animationSteps.length > 0) allSorted(tl);
            const totalComps = animationSteps.filter(step => step.type === 'COMPARE').length;
            const totalSwaps = animationSteps.filter(step => step.type === 'SWAP' ||step.type ==='SHIFT').length;
            document.getElementById('compDisplay').innerText = totalComps;
            document.getElementById('swapDisplay').innerText = totalSwaps;

        }
        function allSorted(tl) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars, {
                backgroundColor: COLORS.SORTED,
                duration: dur(1),
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(1) });
        }

        function Compare(tl,index1, index2) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            
            gsap.to([bars[index1], bars[index2]], {
            backgroundColor: tl.reversed() ? COLORS.DEFAULT : COLORS.COMPARE,                duration: dur(1),
            });
        });
        tl.to({}, { duration: dur(1) });
        tl.call(() => {
                const bars = document.querySelectorAll('.bar');
                gsap.to([bars[index1], bars[index2]], {
                backgroundColor: tl.reversed() ? COLORS.COMPARE : COLORS.DEFAULT,                    duration: dur(0.2),
                });
            });
            tl.to({}, { duration: dur(0.2) });

        }


        function Swap(tl, index1, index2) {
            tl.call(() => {
            const wrappers = document.querySelectorAll('.item-wrapper');
            const column1 = wrappers[index1];
            const column2 = wrappers[index2];

            const bar1 = column1.querySelector('.bar');
            const bar2 = column2.querySelector('.bar');
            const distance = column2.offsetLeft - column1.offsetLeft;
            const moveTl = gsap.timeline();

            moveTl.to([bar1, bar2], {
                backgroundColor: COLORS.SWAP,
                duration: dur(0.5),
            })
            .to(column1, { x: distance, duration: dur(1), ease: "power2.inOut" })
            .to(column2, { x: -distance, duration: dur(1), ease: "power2.inOut" },"<")
            .call(() => {
                    const parent = column1.parentNode;
                    const sibling1 = column1.nextSibling === column2 ? column1 : column1.nextSibling;
                    parent.insertBefore(column1, column2.nextSibling);
                    parent.insertBefore(column2, sibling1);
                    gsap.set(column1, { x: 0 });
                    gsap.set(column2, { x: 0 });
                })
                .to([bar1, bar2], { backgroundColor: COLORS.DEFAULT, ease: "power2.in", duration: dur(0.2) });});
                tl.to({}, { duration: dur(1.7) });
}



        function MARK_SORTED(tl,index) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars[index], {
                backgroundColor: COLORS.SORTED,
                duration: dur(1),
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(1) });
        }



        function ITERATE(tl,index) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars[index], {
                boxShadow: `0px 0px 15px 5px ${COLORS.ITERATE}`,
                duration: dur(1),
                yoyo: true,
                repeat: 1,
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(2) });
        }



        function MARK_MIN(tl,index) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars[index], {
                backgroundColor: COLORS.MIN,
                duration: dur(1),
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(1) });
        }


        function OVERWRITE(tl,index, value, MaxValue) {
            tl.call(() => {
            const column = document.querySelectorAll('.item-wrapper')[index];
            const bar = column.querySelector('.bar');
            const number = column.querySelector('.number');
            const height = (value / MaxValue)*85;
            gsap.to(bar, {
                height: `${height}%`,
                backgroundColor: COLORS.OVERWRITE,
                duration: dur(2),
                ease: "power1.inOut"
            });
            number.innerText = value;
        });
        tl.to({}, { duration: dur(2) });
        tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars[index], {
                backgroundColor: COLORS.DEFAULT,
                duration: dur(0.3),
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(0.3) });        }



        function MARK_PIVOT(tl,index) {
            tl.call(() => {
            const bars = document.querySelectorAll('.bar');
            gsap.to(bars[index], {
                backgroundColor: COLORS.PIVOT,
                duration: dur(1),
                ease: "power1.inOut"
            });});
            tl.to({}, { duration: dur(1) });
            
        }



        function SHIFT(tl,index1, index2) {
            tl.call(() => {
                const wrappers = document.querySelectorAll('.item-wrapper');
                const column1 = wrappers[index1];
                const column2 = wrappers[index2];
                const bar1 = column1.querySelector('.bar');
                const distance = column2.offsetLeft - column1.offsetLeft;
                const moveTl = gsap.timeline();

                moveTl.to(bar1, { backgroundColor: COLORS.SHIFT, duration: dur(0.2) })
                    .to(column1, { y: 150, duration: dur(0.5), ease: "power2.in",opacity: 0.7 }, "<");

                moveTl.to(column1, { x: distance, duration: dur(0.8), ease: "power2.inOut" });

                if (index1 > index2) {
                    for (let i = index2; i < index1; i++) {
                        const colToShift = wrappers[i];
                        const shiftDist = wrappers[i + 1].getBoundingClientRect().left - wrappers[i].getBoundingClientRect().left;
                        moveTl.to(colToShift, { x: shiftDist, duration: dur(0.8), ease: "power2.inOut" }, "<");
                    }
                } else if (index1 < index2) {
                    for (let i = index1 + 1; i <= index2; i++) {
                        const colToShift = wrappers[i];
                        const shiftDist = wrappers[i - 1].getBoundingClientRect().left - wrappers[i].getBoundingClientRect().left;
                        moveTl.to(colToShift, { x: shiftDist, duration: dur(0.8), ease: "power2.inOut" }, "<");
                    }
                }
                moveTl.to(column1, { y: 0, duration: dur(0.5), ease: "power2.out" });
                moveTl.call(() => {
                    const parent = column1.parentNode;
                    if (index1 > index2) {
                        parent.insertBefore(column1, wrappers[index2]);
                    } else {
                        parent.insertBefore(column1, wrappers[index2].nextSibling);
                    }
                    gsap.set(column1, { x: 0, y: 0 ,opacity: 1});
                    if (index1 > index2) {
                        for (let i = index2; i < index1; i++) gsap.set(wrappers[i], { x: 0 });
                    } else {
                        for (let i = index1 + 1; i <= index2; i++) gsap.set(wrappers[i], { x: 0 });
                    }
                })
                .to(bar1, { backgroundColor: COLORS.DEFAULT, ease: "power2.in", duration: dur(0.2) });
            });

            tl.to({}, { duration: dur(2.0) });
        }

        function SUBARRAY(tl, start, end) {
            tl.call(() => {
                const bars = document.querySelectorAll('.bar');
                const targetBars = Array.from(bars).slice(start, end + 1);
                const otherBars = Array.from(bars).filter((_, i) => i < start || i > end);
                gsap.to(targetBars, {
                    opacity: 1,
                    filter: "brightness(100%)",
                    duration: dur(0.5),
                    overwrite: true
                });
                gsap.to(otherBars, {
                    opacity: 0.3,
                    filter: "brightness(50%)",
                    duration: dur(0.5),
                    overwrite: true
                });
            });
            
            tl.to({}, { duration: dur(0.5) });
        }

const COLORS = {
    DEFAULT: '#3498db',
    COMPARE: '#f1c40f',
    SWAP: '#e74c3c', 
    SORTED: '#2ecc71',
    ITERATE: '#00cec9',
    MIN: '#9b59b6', 
    OVERWRITE: '#ff9ff3',
    PIVOT: '#e67e22',
    SHIFT: '#f39c12', 
    SUBARRAY: '#2c3e50'
};

        let speedFactor = 1;
        window.addEventListener('DOMContentLoaded', () => {
            const speedSlider = document.getElementById('speedSlider');
            const speedValue = document.getElementById('speedValue');
            if (speedSlider) {
                speedSlider.addEventListener('input', () => {
                    speedFactor = parseFloat(speedSlider.value) || 1;
                    speedValue.textContent = speedFactor.toFixed(1) + 'x';
                });
            }
        });


document.querySelector("#play").onclick = () => tl.play();
document.querySelector("#pause").onclick = () => tl.pause();
document.querySelector("#resume").onclick = () => tl.resume();
document.querySelector("#reverse").onclick = () => tl.reverse();
document.querySelector("#restart").onclick = () => tl.restart();

// Open Streamlit Report
function openReport() {
    window.open('http://localhost:8501', '_blank');
};

    const fileInput = document.getElementById('fileInput');
    const uploadBtn = document.getElementById('uploadBtn');
    const arrayInput = document.getElementById('arrayInput');

            if (uploadBtn && fileInput) {
                uploadBtn.onclick = () => fileInput.click();
                fileInput.onchange = (event) => {
                    const file = event.target.files[0];
                    if (!file) return;
                    const reader = new FileReader();
                    reader.onload = (e) => {
                        const content = e.target.result;
                        arrayInput.value = content;
                        startVisualizer();
                        fileInput.value = ""; 
                    };
                    reader.readAsText(file);
                };
            }


            const totalComps = animationSteps.filter(step => step.type === 'COMPARE').length;
            const totalSwaps = animationSteps.filter(step => step.type === 'SWAP' || step.type === 'SHIFT').length;
            document.getElementById('compDisplay').innerText = "0";
            document.getElementById('swapDisplay').innerText = "0";