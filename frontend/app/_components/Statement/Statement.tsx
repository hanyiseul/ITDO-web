"use client";

import Title from "@/shared/components/Title/Title"
import { useGSAP } from "@gsap/react";
import gsap from "gsap";
import "./Statement.css"

const Statement = () => {
  useGSAP(() => {
    gsap.from(".statement .title", { y: 40, opacity: 0, duration: 0.8 });
    gsap.from(".statement-desc", { y: 40, opacity: 0, duration: 1 });
  });
  return (
    <>
      <Title title={
        <>
          Most sites are finished on launch day.<br/>
          Ours <span className="textPrimary">start there.</span>
        </>
      } desc="why itdo" />
      <p className="statement-desc">
        대부분의 웹사이트는 오픈하는 날 제작사의 손을 떠납니다.<br />
        ITDO에게는 그날이 시작입니다. <br />
        직접 만든 개발자가 서버와 배포, 장애 대응까지 맡기 때문에 <br />
        문제가 생겨도 누구보다 빠르게 해결할 수 있습니다.
      </p>
    </>
  )
}
export default Statement