"use client";

import Title from "@/shared/components/Title/Title"
import InfoList from "../InfoList/InfoList"
import { useGSAP } from "@gsap/react";
import gsap from "gsap";
import "./Contact.css"
import LinkButton from "../LinkButton/LinkButton";

const Contact = () => {
  useGSAP(() => {
    gsap.from(".contact", { y: 40, opacity: 0, duration: 1 });
  });
  const infoList = [
    { title: "MAIL", desc: "eddy@itnr.co.kr" },
    { title: "TEL", desc: "010-7414-5767" },
    { title: "PM", desc: "연찬민 · 웹서비스팀 팀장" },
  ]
  return (
    <>
      <Title title={<>
          Let&apos;s build something that <span className="textPrimary">lasts.</span>
        </>} 
        desc="03 - contact" />
      <div className="contact-info">
        <p className="desc">아직 정리되지 않은 아이디어여도 괜찮습니다. <br />영업일 기준 5일 안에 담당 팀장이 직접 연락드립니다.</p>
        <InfoList items={infoList}/>
        <LinkButton href="/contact" text="프로젝트 문의서 작성 →" />
      </div>
    </>
  )
}
export default Contact