/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package generative_sampler;


import generative_sampler.RandomChoiceOfSample.perm;
import generative_sampler.ArnySampler.arnyPerm;
import generative_sampler.ReasonSampler.reasonPerm;
import generative_sampler.guitarSamplerAABA.guitarPerm;

/**
 *
 * @author witzg
 */
public class Generative_Sampler {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            perm P = new perm();
            P.start();
            System.out.println("I started");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
    
}
